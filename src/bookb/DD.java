
package bookb;


public class DD {
    
    private String tit;
    private String ctg;
    private String isbn;
    private String aname;
    private String fname;
    private String c;

    public DD(String title, String category, String isbn, String authorName, String firstName) {
        this.tit = title;
        this.ctg = category;
        this.isbn = isbn;
        this.aname = authorName;
        this.fname = firstName;
        this.c = calculateCode();
    }
    
    public void setTitle(String i) { tit = i; }
    public void setCategory(String i) { ctg = i; }
    public void setIsbn(String i) { isbn = i; }
    public void setAuthorName(String i) { aname = i; }
    public void setFirstName(String i) { fname = i; }

    public String getTitle() { return tit; }
    public String getCategory() { return ctg; }
    public String getIsbn() { return isbn; }
    public String getAuthorName() { return aname; }
    public String getFirstName() { return fname; }
    public String getCode() { return c; }

    private String calculateCode() {
        String sName = aname.substring(0, 2);
        String sFName = fname.substring(0, 2);
        String sCate = ctg.substring(0, 2);
        String eIsbn = isbn.substring(isbn.length() - 2);
        return sName + sFName + sCate + eIsbn;
    }
}

