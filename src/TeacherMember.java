public class TeacherMember extends Member
{
    public TeacherMember(String id, String name)
    {
        super(id, name);
    }

    @Override
    public String toString()
    {
        return "Teacher " + super.toString();
    }
}
