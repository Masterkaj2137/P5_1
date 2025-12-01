public class Student {

  private String Name;
  private int Age;
  private String BirthDate;

  public Student(String name, int age) {
    Name = name;
    Age = age;
    BirthDate = "Unknown";
  }

  public Student(String name, int age, String birthDate) {
    Name = name;
    Age = age;
    BirthDate = birthDate;
  }

  public String GetName() { return Name; }
  public int GetAge() { return Age; }
  public String GetBirthDate() { return BirthDate; }

  public String ToString() {
    return Name + " " + Age + " " + BirthDate;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 3) 
      return new Student("ParseError", -1, "Unknown");

    if(data.length == 2)
      return new Student(data[0], Integer.parseInt(data[1]), "Unknown");

    String birthDate = "";
    for(int i = 2; i < data.length; i++) {
      birthDate += data[i];
      if(i < data.length - 1) birthDate += " ";
    }

    return new Student(data[0], Integer.parseInt(data[1]), birthDate);
  }
}
