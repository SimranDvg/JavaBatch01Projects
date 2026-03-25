package CollectionFramwork;

public class Box<T>
{
    T t;
    void setData(T data)
    {
        this.t = data;
    }

    T getData(){
        return t;
    }

    public <T> T printData()
    {
        //System.out.println(getData());
        return (T)this.getData();
    }
}
