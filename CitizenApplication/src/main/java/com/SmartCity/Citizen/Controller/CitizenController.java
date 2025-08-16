package com.SmartCity.Citizen.Controller;



import com.SmartCity.Citizen.Exception.DataValidationException;
import com.SmartCity.Citizen.Exception.FilterException;
import com.SmartCity.Citizen.entity.Citizen;
import com.SmartCity.Citizen.model.AddressRequest;
import com.SmartCity.Citizen.model.CitizenRequest;
import com.SmartCity.Citizen.model.CitizenResponse;
import com.SmartCity.Citizen.model.SearchRequest;
import com.SmartCity.Citizen.service.AddressService;
import com.SmartCity.Citizen.service.CitizenService;
import com.SmartCity.Citizen.service.SearchService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CitizenController {
    @Autowired
    private CitizenService citizenService;

    @Autowired
    private AddressService addressService;

    @Autowired
    private SearchService searchService;



    @PostMapping("/citizen/add")
    public ResponseEntity<String> addCitizen(@RequestBody CitizenRequest citizenRequest){
        citizenService.save(citizenRequest);
        return ResponseEntity.ok("Citizen Saved");
    }

    @GetMapping("/citizen/{id}")
    public ResponseEntity<CitizenResponse> getCitizen(@PathVariable Long id){
        Citizen citizen = citizenService.findById(id);
        return ResponseEntity.ok(citizenService.transformCitizen(citizen));
    }
    @PatchMapping("/citizen/{id}/updateAddress")
    public ResponseEntity<String> updateAddress(@PathVariable Long id,@RequestBody AddressRequest addressRequest){
        Citizen citizen=citizenService.findById(id);
        Long existingAddId=0L;
        if(citizen!=null && citizen.getAddress()!=null){
             existingAddId=citizen.getAddress().getAddressId();
        }
        addressService.save(addressRequest,existingAddId);
        return ResponseEntity.ok("Address update sucessFull");
    }

    @PostMapping("/$earch")
    public ResponseEntity<List<CitizenResponse>> filterCitizen(@RequestBody SearchRequest searchRequest) throws FilterException {
        List<Citizen> citizens=searchService.filterCitizen(searchRequest);
        List<CitizenResponse> citizenRequests=citizens.stream().map(citizen -> citizenService.transformCitizen(citizen)).toList();
        return ResponseEntity.ok(citizenRequests);
    }
    @DeleteMapping("/citizen/delete/{id}")
    public ResponseEntity<String> deleteCitizen(@PathVariable @Min(1) int id) throws DataValidationException {
        citizenService.deleteById((long) id);
        return ResponseEntity.ok("Deleted Successfully");
    }

}
