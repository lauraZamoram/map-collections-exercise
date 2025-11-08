package com.epam.rd.autotasks.collections.map;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.Iterator;

public class BooksCatalog {
    private static final String EOL = System.lineSeparator();;
    private Map<Author, List<Book>> catalog;

    public BooksCatalog() {
        // place your code here
        this.catalog = new TreeMap<>();
    }

    public BooksCatalog(Map<Author, List<Book>> catalog) {
        // place your code here

        if (catalog == null) {
            throw new NullPointerException();
        }
        this.catalog = new TreeMap<>();
        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            this.catalog.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }

    }

    /**
     * Returns a List of books of the specified author.
     *
     * @param author the author of books to search for.
     * @return a list of books or {@code null}
     *         if there is no such author in the catalog.
     */
    public List<Book> findByAuthor(Author author) {
        // place your code here

        if (author == null) {
            throw new NullPointerException();
        }
        return catalog.getOrDefault(author, null);

    }

    /**
     * @return the string representation of all authors
     *         separated by the current operating system {@code lineSeparator}.
     */
    public String getAllAuthors() {
        // place your code here

        StringBuilder sb = new StringBuilder();
        for (Author author : catalog.keySet()) {
            sb.append(author.toString()).append(EOL);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - EOL.length()); // Remove last newline
        }
        return sb.toString();

    }

    /**
     * Searches for pairs of (author, book) by the book title.
     * The pair must be included in the resulting map if the
     * book title contains the specified string matched ignore case.
     * All authors of the book must be specified in the
     * book authors list.
     *
     * @param pattern the string to search for in the book title.
     * @return the map which contains all found books and their authors.
     *         It must be sorted by titles of books, if the titles match,
     *         by increasing cost.
     */
    public Map<Book, List<Author>> findAuthorsByBookTitle(String pattern) {
        // place your code here

        if (pattern == null) {
            throw new NullPointerException();
        }

        Map<Book, List<Author>> result = new TreeMap<>();
        Pattern regex = Pattern.compile(Pattern.quote(pattern), Pattern.CASE_INSENSITIVE);

        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            Author author = entry.getKey();
            for (Book book : entry.getValue()) {
                if (regex.matcher(book.getTitle()).find()) {
                    List<Author> authors = result.get(book);
                    if (authors == null) {
                        authors = new ArrayList<>();
                        result.put(book, authors);
                    }
                    authors.add(author);
                }
            }
        }

        return result.isEmpty() ? null : result;

    }

    /**
     * Searches for all books whose genre list contains the specified string.
     * The book must be included in the resulting list if at least
     * one genre of the book contains the specified pattern ignoring case.
     *
     * @param pattern the string to search for in the book genre list.
     * @return a set of books sorted using natural ordering.
     * @see Book class.
     */
    public Set<Book> findBooksByGenre(String pattern) {
        // place your code here

        if (pattern == null) {
            throw new NullPointerException();
        }

        Pattern regex = Pattern.compile(Pattern.quote(pattern), Pattern.CASE_INSENSITIVE);
        Set<Book> result = new TreeSet<>();

        for (List<Book> books : catalog.values()) {
            for (Book book : books) {
                for (String genre : book.getGenres()) {
                    if (regex.matcher(genre).find()) {
                        result.add(book);
                        break;
                    }
                }
            }
        }

        return result.isEmpty() ? null : result;

    }

    /**
     * Searches for authors of the specified book.
     *
     * @param book the book.
     * @return a list of authors of the specified book.
     * @throws NullPointerException if the parameter is {@code null}
     */
    public List<Author> findAuthorsByBook(Book book) {
        // place your code here

        if (book == null) {
            throw new NullPointerException();
        }

        List<Author> authors = new ArrayList<>();
        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            for (Book b : entry.getValue()) {
                if (b.equals(book)) {
                    authors.add(entry.getKey());
                    break;
                }
            }
        }

        return authors.isEmpty() ? null : authors;

    }

    @Override
    public String toString() {
        // place your code here

        
StringBuilder sb = new StringBuilder();
        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            sb.append(entry.getKey()).append(":").append(EOL);
            for (Book book : entry.getValue()) {
                sb.append(book).append(EOL);
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - EOL.length()); // Remove last newline
        }
        return sb.toString();


    }
}
