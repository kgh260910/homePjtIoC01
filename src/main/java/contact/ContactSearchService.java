package contact;

public class ContactSearchService {
	
	final private ContactDao contactDao;
	
	public ContactSearchService(ContactDao contactDao) {
		this.contactDao = contactDao;
	}

}
