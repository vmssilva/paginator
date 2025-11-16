package com.github.vmssilva.paginator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ListPaginatorTest {

    @Test
    @DisplayName("Should create paginator with default page size")
    void testConstructorDefaultPageSize() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3));

        assertEquals(1, paginator.pageCount()); // 3 elements with page size 10
        assertEquals(3, paginator.totalElements());
    }

    @Test
    @DisplayName("Should create paginator with custom page size")
    void testConstructorCustomPageSize() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3), 2);
        assertEquals(2, paginator.pageCount());
    }

    @Test
    @DisplayName("Should throw exception for negative page size")
    void testConstructorInvalidPageSize() {
        assertThrows(IllegalArgumentException.class,
                () -> new ListPaginator<>(List.of(1, 2), -1));
    }

    @Test
    @DisplayName("Should throw exception when list is null")
    void testConstructorNullList() {
        assertThrows(NullPointerException.class,
                () -> new ListPaginator<>(null, 10));
    }

    @Test
    @DisplayName("Should get first page correctly")
    void testGetFirstPage() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3, 4, 5), 2);

        List<Integer> page = paginator.getFirstPage();
        assertEquals(List.of(1, 2), page);
    }

    @Test
    @DisplayName("Should get last page correctly")
    void testGetLastPage() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3, 4, 5), 2);

        List<Integer> page = paginator.getLastPage();
        assertEquals(List.of(5), page);
    }

    @Test
    @DisplayName("Should get valid pages correctly")
    void testGetPage() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3, 4, 5), 2);

        assertEquals(List.of(1, 2), paginator.getPage(0));
        assertEquals(List.of(3, 4), paginator.getPage(1));
        assertEquals(List.of(5), paginator.getPage(2));
    }

    @Test
    @DisplayName("Should throw exception when getting invalid page index")
    void testGetPageInvalidIndex() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3), 2);

        assertThrows(IllegalArgumentException.class, () -> paginator.getPage(-1));
        assertThrows(IllegalArgumentException.class, () -> paginator.getPage(2)); 
    }

    @Test
    @DisplayName("Should return correct total number of elements")
    void testTotalElements() {
        ListPaginator<Integer> paginator = new ListPaginator<>(List.of(1, 2, 3, 4), 2);

        assertEquals(4, paginator.totalElements());
    }

    @Test
    @DisplayName("Should calculate page count correctly")
    void testPageCount() {
        ListPaginator<Integer> paginator1 = new ListPaginator<>(List.of(1, 2, 3, 4, 5), 2);
        ListPaginator<Integer> paginator2 = new ListPaginator<>(List.of(), 2);

        assertEquals(3, paginator1.pageCount());
        assertEquals(0, paginator2.pageCount());
    }
}
