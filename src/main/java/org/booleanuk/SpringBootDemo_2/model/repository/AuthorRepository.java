package org.booleanuk.SpringBootDemo_2.model.repository;

import org.booleanuk.SpringBootDemo_2.model.pojo.Author;

import java.util.ArrayList;
import java.util.List;

// @Repository
public class AuthorRepository {

    // FAKE DB PART
    private List<Author> authors;

    public AuthorRepository() {

        authors = new ArrayList<>();

        authors.add(new Author("Sir Laughsalot", "giggles@chuckle.com"));
        authors.add(new Author("Pun E. Writer", "wordplay@punmail.com"));
        authors.add(new Author("Chuck L. Norris", "roundhouse@dojo.net"));
        authors.add(new Author("Page Turner", "pageturner@novelmail.org"));
        authors.add(new Author("Al B. Back", "comeback@storytime.io"));
        authors.add(new Author("Ima Scribbler", "scribbles@doodle.net"));
        authors.add(new Author("Fiction McFakerson", "madeup@fantasy.edu"));
        authors.add(new Author("Narr Ator", "voiceover@plotline.tv"));
        authors.add(new Author("Plot Twistington", "surprise@novelplots.org"));
        authors.add(new Author("Olivia Quill", "featherpen@classics.co"));
    }
    // ---------------------

    public List<Author> getAll() {

        return authors;
    }

    public Author getById(int id)
        throws Exception
        {

//        for (Author author : authors)
//            if (author.getId() == id)
//                return author;

//        Author author = authors.stream()
//                        .filter(a -> a.getId() == id)
//                        .findFirst()
//                        .orElse(null);
//
//        if (author == null)
//            throw new Exception("Not found");

        return authors.stream()
                    .filter(a -> a.getId() == id)
                    .findFirst()
                    .orElseThrow(() -> new Exception("Not found"));
    }

    public void createAuthor(Author author) {

        authors.add(author);
    }

    public void deleteById(int id) {

        authors = authors.stream().filter(a -> a.getId() != id).toList();
    }
}
