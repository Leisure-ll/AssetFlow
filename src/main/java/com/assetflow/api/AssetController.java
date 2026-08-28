package com.assetflow.api;
import com.assetflow.domain.*; import com.assetflow.service.AssetService; import org.springframework.web.bind.annotation.*; import javax.validation.Valid; import java.time.LocalDate; import java.util.*; import java.math.BigDecimal;
@RestController @RequestMapping("/api/assets") public class AssetController { private final AssetService service; public AssetController(AssetService s){service=s;}
 @GetMapping public Collection<Asset> list(@RequestParam(required=false) String keyword){return service.list(keyword);}
 @PostMapping public Asset create(@Valid @RequestBody Asset a){return service.create(a);}
 @GetMapping("/{id}") public Asset get(@PathVariable String id){return service.get(id);}
 @PostMapping("/{id}/approvals") public Approval apply(@PathVariable String id,@RequestParam String type,@RequestParam(defaultValue="operator") String applicant){return service.apply(id,type,applicant);}
 @PostMapping("/{id}/inventory") public InventoryRecord inventory(@PathVariable String id,@RequestParam String result,@RequestParam(defaultValue="operator") String operator,@RequestParam(required=false) String remark){return service.inventory(id,operator,result,remark);}
 @GetMapping("/{id}/depreciation") public Map<String,Object> depreciation(@PathVariable String id,@RequestParam(required=false) String asOf){LocalDate date=asOf==null?LocalDate.now():LocalDate.parse(asOf);BigDecimal value=service.depreciation(id,date);Map<String,Object> r=new LinkedHashMap<>();r.put("asOf",date);r.put("accumulatedDepreciation",value);r.put("netBookValue",service.get(id).getOriginalValue().subtract(value));return r;}
}
