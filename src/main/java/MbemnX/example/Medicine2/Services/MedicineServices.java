package MbemnX.example.Medicine2.Services;

import MbemnX.example.Medicine2.Model.Medicine;
import MbemnX.example.Medicine2.Repository.MedicineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineServices {
     private final MedicineRepository medicineRepository;
     public MedicineServices(MedicineRepository medicineRepository){
         this.medicineRepository = medicineRepository;
     }

     public List<Medicine> findAll(){
         return medicineRepository.findAll();
     }

     public Medicine saveMedicine(Medicine medicine){
      if (medicine.getName()==null || medicine.getName().isEmpty()){
          throw new RuntimeException("Name is Obligatory.");
      }
      return medicineRepository.saveMedicine(medicine);
     }
}
