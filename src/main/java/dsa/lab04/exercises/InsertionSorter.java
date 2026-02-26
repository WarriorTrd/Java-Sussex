package dsa.lab04.exercises;

import dsa.lab02.base.StaticSequence;
import dsa.lab04.base.Sorter;

import java.util.Comparator;

/**
 * Insertion sort.
 */
public class InsertionSorter
  implements Sorter
{

  @Override
  public <Item> void sort(
    StaticSequence<Item> items,
    Comparator<Item> comparator)
  {

    for(int i = 1; i < items.size(); i++){
      int j = i;
      while(j > 0 && comparator.compare(items.get(j - 1), items.get(j)) >= 0){
        items.swap(j - 1, j);
        j--;
      }
    }

  }}


