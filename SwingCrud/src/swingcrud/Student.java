package swingcrud;


public class Student { String fname,lname,id;

    public Student(String fname, String lname, String id){
        this.fname = fname;
        this.lname = lname;
        this.id = id;

    }

    public String getLname(){
        return this.lname;
    }
    public String getFname(){
        return this.fname;
    }
    public String getId(){return this.id;}

    }
