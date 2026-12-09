class Student {
    private String regNo;
    private String nic;
    private String name;
  //  private String birthday;
    private int prfMark;
    private int dbmsMark;

    public Student(String regNo, String nic, String name, int prfMark, int dbmsMark ) {
        this.regNo = regNo;
        this.nic = nic;
      //   this.birthday = birthday;
        this.name = name;
        this.prfMark = prfMark;
        this.dbmsMark = dbmsMark;
         
    }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getPrfMark() { return prfMark; }
    public void setPrfMark(int prfMark) { this.prfMark = prfMark; }
    public int getDbmsMark() { return dbmsMark; }
    public void setDbmsMark(int dbmsMark) { this.dbmsMark = dbmsMark; }
 /* public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }  */
}
