package contact;

public class ContactSearchService {
	
	final private ContactDao contactDao;
	
	public ContactSearchService(ContactDao contactDao) {
		this.contactDao = contactDao;
	}
	
	public ContactSet searchContact(String name) {
		
		if(verify(name)) {
			return contactDao.select(name);
			
		} else {
			System.out.println("Contact information is available");
			
		}
		
		return null;
	}

	
	public boolean verify(String name) {
		
		ContactSet contactSet = contactDao.select(name);
		return contactSet != null ? true : false;
	}
	
}
