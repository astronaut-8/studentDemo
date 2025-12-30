package adminEnd.stuManagement.Mapper;
import adminEnd.stuManagement.entity.*;

import java.util.ArrayList;
import java.util.Map;

public interface studentSearch {
    ArrayList<searchStu> search (Map<String,String> map);
}
