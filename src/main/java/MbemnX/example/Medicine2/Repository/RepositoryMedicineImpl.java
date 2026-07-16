package MbemnX.example.Medicine2.Repository;

import MbemnX.example.Medicine2.Model.Medicine;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RepositoryMedicineImpl implements MedicineRepository {

    private List<Medicine> stockage = new ArrayList<>();
    private Long compeur =1L;

    @Override
    public List<Medicine> findAll() {
        return stockage;
    }

    @Override
    public Medicine saveMedicine(Medicine medicine) {
        medicine.setId(compeur++);
        stockage.add(medicine);
        return medicine;
    }
}
