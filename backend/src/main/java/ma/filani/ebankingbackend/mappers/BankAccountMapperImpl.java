package ma.filani.ebankingbackend.mappers;

import ma.filani.ebankingbackend.dtos.AccountOperationDTO;
import ma.filani.ebankingbackend.dtos.CurrentAccountDTO;
import ma.filani.ebankingbackend.dtos.CustomerDTO;
import ma.filani.ebankingbackend.dtos.SavingAccountDTO;
import ma.filani.ebankingbackend.entities.AccountOperation;
import ma.filani.ebankingbackend.entities.CurrentAccount;
import ma.filani.ebankingbackend.entities.Customer;
import ma.filani.ebankingbackend.entities.SavingAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class BankAccountMapperImpl {


    public CustomerDTO fromCustomerToCustomerDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        BeanUtils.copyProperties(customer, dto);
        return dto;
    }

    public Customer fromCustomerDTOToCustomer(CustomerDTO dto) {
        Customer entity = new Customer();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }


    public CurrentAccountDTO fromCurrentAccountToCurrentAccountDTO(CurrentAccount entity) {
        CurrentAccountDTO dto = new CurrentAccountDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setType("CurrentAccount");
        return dto;
    }


    public SavingAccountDTO fromSavingAccountToSavingAccountDTO(SavingAccount entity) {
        SavingAccountDTO dto = new SavingAccountDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setType("SavingAccount");
        return dto;
    }


    public AccountOperationDTO fromAccountToAccountOperationDTO(AccountOperation entity) {
        AccountOperationDTO dto = new AccountOperationDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
