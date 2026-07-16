package MbemnX.example.Medicine2.Repository;

import MbemnX.example.Medicine2.Model.Medicine;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicineRepository {

   List<Medicine> findAll();

    Medicine saveMedicine(Medicine medicine);


}
