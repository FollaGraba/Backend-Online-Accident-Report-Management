package com.spring.Econstat.Service;
import com.spring.Econstat.Entities.Croquis;

import java.util.List;

public interface CroquisServiceInterface {
    Croquis saveCroquis(List<String> imagePartsIds);

}
