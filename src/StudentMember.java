public class StudentMember extends Member
{
    public StudentMember(String id, String name)
    {
        super(id, name);
    }

    @Override
    public String toString()
    {
        return "Student " + super.toString();
    }
}