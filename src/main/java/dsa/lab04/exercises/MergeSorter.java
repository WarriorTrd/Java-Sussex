package dsa.lab04.exercises;

import dsa.lab02.base.StaticSequence;
import dsa.lab02.exercises.StaticArray;
import dsa.lab04.base.Sorter;

import java.util.Comparator;

/**
 * Merge sort.
 */
public class MergeSorter
  implements Sorter
{

  @Override
  public <Item> void sort(
    StaticSequence<Item> items,
    Comparator<Item> comparator)
  {
    int size = items.size();
    if (size <=1){
      return;
    }
    else{
      int sizel=size/2;
      int sizer=size-sizel;
      StaticArray<Item> itemsl=new StaticArray<>((Item[]) new Object[sizel]);
      StaticArray<Item> itemsr=new StaticArray<>((Item[]) new Object[sizer]);

      for(int l=0;l<sizel;l++){
        itemsl.set(l, items.get(l));


      }
      for(int r=0;r<sizel;r++){
        itemsr.set(r, itemsr.get(r));
      }




    }
    // TODO: Implement MergeSorter.sort(
    //                   StaticSequence<Item> items,
    //                   Comparator<Item> comparator)
  }

}
