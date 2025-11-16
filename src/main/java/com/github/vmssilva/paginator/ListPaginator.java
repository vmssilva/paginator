package com.github.vmssilva.paginator;

import java.util.*;

/**
 * A simple paginator for lists. It divides a list into pages of fixed size
 * and allows retrieving specific pages or iterating through them.
 *
 * @param <T> The type of the elements in the list.
 */
public class ListPaginator<T> {

  private List<T> contents;
  private int maxElementsPerPage;

  /**
   * Creates a paginator with a default page size of 10 elements.
   *
   * @param list The list to paginate. Must not be null.
   */
  public ListPaginator(List<T> list) {
      this(list, 10);
  }
  
  /**
   * Creates a paginator with a custom number of elements per page.
   *
   * @param list               The list to paginate. Must not be null.
   * @param maxElementsPerPage The maximum number of elements per page. Must not be negative.
   */
  public ListPaginator(List<T> list, int maxElementsPerPage) {
    if (maxElementsPerPage < 0)
      throw new IllegalArgumentException("Number of elements per page cannot be negative.");
      
    this.maxElementsPerPage = maxElementsPerPage;
    this.contents = Objects.requireNonNull(list);
  }

  /**
   * Retrieves a page by its index.
   *
   * @param index The index of the page (0-based).
   * @return An unmodifiable list containing the elements of the requested page.
   * @throws IllegalArgumentException If the index is out of bounds.
   */
  public List<T> getPage(int index) {
    if (index < 0 || index >= pageCount())
      throw new IllegalArgumentException("Invalid page index.");
    
    int from = index * maxElementsPerPage;
    int to = (from + maxElementsPerPage >= contents.size()) ? contents.size() : from + maxElementsPerPage;

    return Collections.unmodifiableList(contents.subList(from, to));
  }
  
  /**
   * Retrieves the first page of the list.
   *
   * @return The first page.
   */
  public List<T> getFirstPage() {
    return getPage(0);
  }

  /**
   * Retrieves the last page of the list.
   *
   * @return The last page.
   */
  public List<T> getLastPage() {
    return getPage(pageCount() -1);
  }

  /**
   * @return Total number of elements in the list.
   */
  public int totalElements() {
    return contents.size();
  }

  /**
   * @return The total number of pages.
   */  
  public int pageCount() {
    return (int) Math.ceil((double) this.contents.size() / maxElementsPerPage);
  }

}
