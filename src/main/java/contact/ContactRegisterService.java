package contact;

import org.springframework.beans.factory.annotation.Autowired;

public class ContactRegisterService {
	
	@Autowired
	private ContactDao contactDao;
	
	public ContactRegisterService() {
	}
	
	public ContactRegisterService(ContactDao contactDao) {
		this.contactDao = contactDao;
	}

	public void register(ContactSet contactSet) {
		String name = contactSet.getName();
		if (verify(name)) {
			contactDao.insert(contactSet);
			
		} else {
			System.out.println("이미 존재하는 이름입니다.");
		}
	}
	
	
	public boolean verify(String name) {
		
		ContactSet contactSet = contactDao.select(name);
		return contactSet == null ? true : false;
	}
	
	

}
