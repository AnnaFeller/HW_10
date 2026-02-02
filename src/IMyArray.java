//public interface IMyArray<E> {
//    boolean add(E obj); //просто в конец
//
//    boolean add(int index, E obj); //обьяект добавляется по индексу
//
//    E get(int index);
//
//    int size();
//
//    int indexOf(E obj);
//    int lastIndexOf(E obj);
//
//    int lastIndexOF(E obj);
//
//    E remove(int index);  //Удаляем ПО ИНДЕКСУ
//
//    boolean remove(E obj);//Удаляем ПО ЗНАЧЕНИЮ
//
//    boolean contains(E obj);
//
//    Object[] toArray();//возвращает все элементы коллекции в виде массива
//}//все мептоды бещз мадификатора в интерфейсе public ubstrakt

public interface IMyArray<E> {
    boolean add(E obj);
    boolean add(int index, E obj);

    E get(int index);
    int size();

    int indexOf(E obj);
    int lastIndexOF(E obj);

    E remove(int index);
    boolean remove(E obj);

    boolean contains(E obj);

    Object[] toArray();

}
