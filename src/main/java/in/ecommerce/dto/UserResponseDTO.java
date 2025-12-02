package in.ecommerce.dto;

public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String accountNumber;
	public UserResponseDTO(Long id, String name, String email, String accountNumber) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.accountNumber = accountNumber;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
    
}
