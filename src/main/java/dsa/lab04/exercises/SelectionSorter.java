package dsa.lab04.exercises;

import dsa.lab02.base.StaticSequence;
import dsa.lab04.base.Sorter;

import java.util.Comparator;

/**
 * Selection sort.
 */
public class SelectionSorter
  implements Sorter
{

  @Override
  public <Item> void sort(
    StaticSequence<Item> items,
    Comparator<Item> comparator)
  {

    for(int i = 0; i < items.size(); i++){
      int min = i;
      for(int j = i + 1; j < items.size(); j++){
        if(comparator.compare(items.get(j),items.get(min))<0){
          min = j;
        }
      }
      items.swap(i, min);
    }
    // TODO: Implement SelectionSorter.sort(
    //                   StaticSequence<Item> items,
    //                   Comparator<Item> comparator)
  }

}
