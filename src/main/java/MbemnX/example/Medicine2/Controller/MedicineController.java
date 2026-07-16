package MbemnX.example.Medicine2.Controller;

import MbemnX.example.Medicine2.Model.Medicine;
import MbemnX.example.Medicine2.Services.MedicineServices;
import org.apache.catalina.LifecycleState;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController {
    private final MedicineServices medicineServices;
    public MedicineController(MedicineServices medicineServices){
        this.medicineServices = medicineServices;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Medicine>> findAll(){
     return ResponseEntity.ok(medicineServices.findAll());
    }


    @PostMapping
  public ResponseEntity<Medicine> saveMedicine(  @RequestBody Medicine medicine){
    Medicine newMedicine = medicineServices.saveMedicine(medicine);
    return ResponseEntity.ok(medicine);
    }

}
