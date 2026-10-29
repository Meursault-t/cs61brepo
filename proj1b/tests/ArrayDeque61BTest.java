import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Deque;
import java.util.List;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

public class ArrayDeque61BTest {

     @Test
     @DisplayName("ArrayDeque61B has no fields besides backing array and primitives")
     void noNonTrivialFields() {
         List<Field> badFields = Reflection.getFields(ArrayDeque61B.class)
                 .filter(f -> !(f.getType().isPrimitive() || f.getType().equals(Object[].class) || f.isSynthetic()))
                 .toList();

         assertWithMessage("Found fields that are not array or primitives").that(badFields).isEmpty();
     }

     @Test
    // This test verifies that addFirst without resizing
    void addFirstaddLastWithoutResizing() {
         Deque61B<Integer> list = new ArrayDeque61B<> ();
         list.addFirst(4);
         list.addFirst(66);
         list.addFirst(90);
         list.addLast(9);
         list.addLast(34);
         list.addFirst(0);
         assertThat(list.toList()).containsExactly(0,90,66,4,9,34).inOrder();
    }

    @Test
    // This test verifies that get works properly.(without resizing)
    void getBasicTest() {
         Deque61B<Integer> list = new ArrayDeque61B<>();
        list.addFirst(4);
        list.addFirst(66);
        list.addFirst(90);
        list.addLast(9);
        list.addLast(34);
        list.addFirst(0);
        assertThat(list.get(0)).isEqualTo(0);
        assertThat(list.get(5)).isEqualTo(34);
        assertThat(list.get(4)).isEqualTo(9);

    }

    @Test
    // tests isEmpty (without resizing)
    void isEmptyBasicTest() {
        Deque61B<Integer> list = new ArrayDeque61B<>();
        assertThat(list.isEmpty()).isEqualTo(true);
        list.addLast(9);
        assertThat(list.isEmpty()).isEqualTo(false);

    }

    @Test
    // tests if size() outputs correct size.
    void sizeBasicTest() {
        Deque61B<Integer> list = new ArrayDeque61B<>();
        assertThat(list.size()).isEqualTo(0);
        list.addFirst(4);
        assertThat(list.size()).isEqualTo(1);
        list.addFirst(66);
        list.addFirst(90);
        list.addLast(9);
        list.addLast(34);
        list.addFirst(0);
        assertThat(list.size()).isEqualTo(6);
    }

    @Test
    //tests toList
    void toListBasicTest() {
        Deque61B<Integer> list = new ArrayDeque61B<> ();
        list.addFirst(4);
        list.addFirst(66);
        list.addFirst(90);
        list.addLast(9);
        list.addLast(34);
        list.addFirst(0);
        assertThat(list.toList()).containsExactly(0,90,66,4,9,34);
    }

    @Test
    //This tests if removeFirst() runs correctly
    void removeFirstAndRemoveLastBasicTest() {
        Deque61B<Integer> list = new ArrayDeque61B<>();
        list.addFirst(4);
        list.removeFirst();
        assertThat(list.get(0)).isEqualTo(null);
        list.addFirst(66);
        list.addFirst(90);
        list.addLast(9);
        list.addLast(34);
        list.addFirst(0);
        list.removeFirst();
        assertThat(list.get(0)).isEqualTo(90);
        list.removeLast();
        assertThat(list.get(2)).isEqualTo(9);
        list.removeLast();
        assertThat(list.get(1)).isEqualTo(66);
        assertThat(list.size()).isEqualTo(2);
     }

     @Test
    //tests resizeUp()
    void resizeUpAndDownTest() {
         Deque61B<Integer> list = new ArrayDeque61B<>();
         list.addFirst(1);
         list.addFirst(2);
         list.addLast(3);
         list.addFirst(4);
         list.addFirst(5);
         list.addLast(6);
         list.addFirst(7);
         list.addLast(8);
         list.addLast(9);
         assertThat(list.toList()).containsExactly(7,5,4,2,1,3,6,8,9).inOrder();
         assertThat(list.size()).isEqualTo(9);
         for (int i = 0; i < 100; i++) {
             list.addLast(i);
         }
         for (int i = 0; i < 100; i++) {
             list.removeLast();
         }
         for (int i = 0; i < 100; i++) {
             list.addFirst(i);
             list.addLast(i+1);
         }
         for (int i = 0; i < 200; i++) {
             list.removeFirst();
         }
         list.removeLast();
    }
}
