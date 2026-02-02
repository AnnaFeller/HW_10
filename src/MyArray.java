import java.util.Arrays;

public class MyArray <E> implements IMyArray<E>{
private static final int CAPACITY = 16;//16 - начальная вместимость
    private Object[] array;
    private int size = 0;

    public MyArray(int capacity) {
        this.array = new Object[capacity]; //
        //Object[] array = new Object[capacity] -->есть разница (переприсваевание)

    }
    public MyArray() {
        this(CAPACITY);
    }


    @Override
    public boolean add(E obj) {
        if (obj == null)
            return false;
        if (size == array.length)
            allocateArray();
        array[size++] = obj;
        return true;
    }


    private void allocateArray() {
        array = Arrays.copyOf(array, array.length * 2);


    }


    @Override
    public boolean add(int index, E obj) {
        if (index < 0 || index > size)
            return false;
        if (index == size)
            return add(obj);
        if (size == array.length)
            allocateArray();
        System.arraycopy(array, index, array, index + 1, size - index);
        // 1 3 5 6 7 (4)=> 2(4) => 1 3 5 5 6 7=> 1 3 4 5 6 7
        array[index] = obj;
        size++;
        return true;
    }


    @SuppressWarnings("unchecked")
    @Override
    public E get(int index) {
        if (index < 0 || index >= size)
            return null;
        return (E) array[index];
    }


    @Override
    public int size() {
        return size;
    }


    // obj1 obj2 obj3 => set(obj2)=null
    @Override
    public int indexOf(E obj) {
        if (obj == null) {
            for (int i = 0; i < size; i++) {
                if (array[i] == null)
                    return i;
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (obj.equals(array[i]))
                    return i;
            }
        }


        return -1;
    }


    @Override
    public int lastIndexOF(E obj) {
        if (obj == null) {
            for (int i = size - 1; i >= 0; i--) {
                if (array[i] == null)
                    return i;
            }
        } else {
            for (int i = size - 1; i >= 0; i--) {
                if (obj.equals(array[i]))
                    return i;
            }
        }


        return -1;
    }



    @SuppressWarnings("unchecked")
    @Override
    public E remove(int index) {
        if (index < 0 || index >= size)
            return null;
        E res = (E) array[index];
        if (index < size - 1) {
            System.arraycopy(array, index + 1, array, index, size - index - 1);
        }
        // 1 3 4 5 6 7=> 1 3 5 6 7 7
        array[size - 1] = null;// --size
        size--;
        return res;
    }


    @Override
    public boolean remove(E obj) {
        int index = indexOf(obj);
        if (index < 0)
            return false;
        remove(index);
        return true;
    }


    // return obj !=null && indexOf(obj)>=0?remove(index)!=null
    // :obj ==null && indexOf(obj)>=0? remove(index)==null:false;
    @Override
    public boolean contains(E obj) {


        return indexOf(obj) >= 0;
    }


    @Override
    public Object[] toArray() {


        return Arrays.copyOf(array, size);
    }


    public boolean addAll(MyArray<E> other) {
        if(other == null){
            return false;
        }
        boolean added = false;
        for(int i = 0; i<other.size() ;i++){
if(add(other.get(i))){
    added = true;
}
        }
        return added;
    }



    public boolean addAll(int index, MyArray<E> other) {
        if (other == null) {
            return false;
        }

        if (index < 0 || index > size) {
            return false;
        }

        boolean added = false;
        int thisInd = index;

        for (int i = 0; i < other.size(); i++) {
            E element = other.get(i);
            if (add(thisInd, element)) {
                added = true;
                thisInd++;
            }
        }

        return added;
    }


    public boolean removeAll(MyArray<E> other) {
            if (other == null) {
                return false;
            }
            boolean removed = false;
            for(int i = 0 ; i < other.size(); i++){
                E element = other.get(i);
                if(contains(element)){
                    if(remove(element)){
                        removed = true;
                    }
                }
            }
            return removed;
        }
    }

