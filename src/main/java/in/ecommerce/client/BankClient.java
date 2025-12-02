package in.ecommerce.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import in.banking.dto.FundTransferDTO;

@FeignClient(name = "BankingApp")
public interface BankClient {

    @PostMapping("/transfer")
    ResponseEntity<String> transferAmount(@RequestBody FundTransferDTO dto);
}


