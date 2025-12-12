package com.example.books.config;

import com.example.books.entity.Book;
import com.example.books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final BookRepository bookRepository;
    
    @Autowired
    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        if (bookRepository.count() == 0) {
            createBooksWithCovers();
        }
    }
    
    private void createBooksWithCovers() throws Exception {
        // Russian Literature
        addBook("War and Peace", "Leo Tolstoy", "Novel", 1869, "An epic novel that chronicles the French invasion of Russia and the Napoleonic era through five aristocratic families.", "#8B0000");
        addBook("Crime and Punishment", "Fyodor Dostoevsky", "Novel", 1866, "A psychological thriller about a young man who commits murder and grapples with its moral consequences.", "#000080");
        addBook("Eugene Onegin", "Alexander Pushkin", "Novel in verse", 1833, "A classic novel in verse about a cynic and a romantic heroine in Imperial Russia.", "#DAA520");
        addBook("Dead Souls", "Nikolai Gogol", "Poem", 1842, "A satirical novel about Pavel Chichikov traveling through Russia purchasing names of dead serfs.", "#2F4F4F");
        addBook("The Brothers Karamazov", "Fyodor Dostoevsky", "Novel", 1879, "An exploration of faith, doubt, morality, and free will through the story of three brothers.", "#5C4033");
        addBook("Anna Karenina", "Leo Tolstoy", "Novel", 1877, "A tragic love story set against the backdrop of Russian society and rural life.", "#8B1A1A");
        addBook("The Master and Margarita", "Mikhail Bulgakov", "Novel", 1967, "A satirical fantasy novel interweaving Soviet Moscow, ancient Jerusalem, and the supernatural.", "#4B0082");
        addBook("Notes from Underground", "Fyodor Dostoevsky", "Novella", 1864, "A philosophical novella exploring alienation and the human condition in modern society.", "#2C3E50");
        addBook("Oblomov", "Ivan Goncharov", "Novel", 1859, "A satirical examination of Russian society through the story of a man who rarely leaves his sofa.", "#DAA520");
        addBook("Demons", "Fyodor Dostoevsky", "Novel", 1872, "A political thriller about revolutionary conspirators and their moral corruption.", "#8B0000");
        
        // Kazakh Literature (Казахская литература)
        addBook("Abai Kunanbayev", "Abai Kunanbayev", "Poetry", 1870, "The most famous Kazakh poet and philosopher, founder of modern Kazakh literature.", "#1A5490");
        addBook("The Wrath of the Steppes", "Ilyas Esenberlin", "Novel", 1970, "An epic novel about the history and spirit of the Kazakh people across centuries.", "#2F5F75");
        addBook("Nomadic Soul", "Mukhtarbay Otepbayev", "Poetry", 1950, "Traditional Kazakh poetry reflecting the nomadic life and values of the steppes.", "#3E5C76");
        addBook("The Beauties of the Steppe", "Saken Seifullin", "Poetry", 1930, "Romantic poetry about the Kazakh landscape and cultural heritage.", "#1B4965");
        addBook("Kozha's Wisdom", "Mukhtar Auezov", "Novel", 1938, "A masterpiece of Kazakh literature depicting the life of a legendary hero and philosopher.", "#2C5282");
        addBook("The Path to Freedom", "Magzhan Zhumabayev", "Poetry", 1920, "Modern Kazakh poetry about liberation and national awakening.", "#34495E");
        addBook("Love in the Steppe", "Aygerim Kasymova", "Novel", 2000, "A contemporary Kazakh novel exploring love and tradition in modern times.", "#16A085");
        addBook("The Golden Valley", "Jaiym Kazhgaliyev", "Novel", 1965, "An epic about the construction and development of Kazakhstan's modern infrastructure.", "#D35400");
        addBook("Legends of the Mountains", "Talip Abdikov", "Stories", 1980, "Traditional Kazakh folk tales and legends passed down through generations.", "#8E44AD");
        addBook("The Heart of Karaganda", "Anuarbek Doszhanov", "Novel", 1985, "A novel about industrial development and human struggle in Central Asia.", "#C0392B");
        
        // Western Classics (Западная классика)
        addBook("Pride and Prejudice", "Jane Austen", "Novel", 1813, "A romantic novel about Elizabeth Bennet and Mr. Darcy navigating love and societal expectations.", "#FFB6C1");
        addBook("Wuthering Heights", "Emily Brontë", "Novel", 1847, "A gothic romance set on the Yorkshire moors exploring themes of love and revenge.", "#8B4789");
        addBook("Jane Eyre", "Charlotte Brontë", "Novel", 1847, "A coming-of-age novel about an orphaned girl and her independence, love, and morality.", "#8B3A62");
        addBook("The Great Gatsby", "F. Scott Fitzgerald", "Novel", 1925, "A masterpiece of American literature exploring wealth, love, and the American Dream.", "#DAA520");
        addBook("Moby Dick", "Herman Melville", "Novel", 1851, "An epic adventure novel about Captain Ahab's obsessive quest to hunt the white whale.", "#4A708B");
        addBook("1984", "George Orwell", "Novel", 1949, "A dystopian novel exploring totalitarianism, surveillance, and individual freedom.", "#8B0000");
        addBook("The Count of Monte Cristo", "Alexandre Dumas", "Novel", 1844, "An adventure novel about revenge, redemption, and the power of patience.", "#FFD700");
        addBook("Don Quixote", "Miguel de Cervantes", "Novel", 1605, "A satirical novel about an idealistic knight-errant on comic adventures through Spain.", "#CD5C5C");
        addBook("Frankenstein", "Mary Shelley", "Novel", 1818, "A gothic science fiction novel exploring the boundaries of life, death, and morality.", "#2F4F4F");
        addBook("The Odyssey", "Homer", "Epic", 800, "An ancient Greek epic about Odysseus's long journey home after the Trojan War.", "#4B0082");
        
        // European Classics
        addBook("Les Misérables", "Victor Hugo", "Novel", 1862, "An epic novel set during the French Revolution exploring love, justice, and redemption.", "#8B0000");
        addBook("The Three Musketeers", "Alexandre Dumas", "Novel", 1844, "An adventure novel about friendship, loyalty, and intrigue in 17th century France.", "#FFD700");
        addBook("Hamlet", "William Shakespeare", "Drama", 1601, "A tragic play about a Danish prince seeking revenge and questioning reality and madness.", "#4B0082");
        addBook("Macbeth", "William Shakespeare", "Drama", 1606, "A tragedy about ambition, power, and the corrupting influence of evil.", "#8B0000");
        addBook("The Divine Comedy", "Dante Alighieri", "Poetry", 1320, "An allegorical epic poem describing the poet's journey through hell, purgatory, and paradise.", "#FFD700");
        addBook("Faust", "Johann Wolfgang von Goethe", "Drama", 1808, "A philosophical drama about a scholar's deal with the devil and his quest for knowledge.", "#8B4513");
        addBook("Anna Karenina", "Leo Tolstoy", "Novel", 1877, "A tragic romance exploring love, society, and the search for meaning in life.", "#8B1A1A");
        addBook("The Hunchback of Notre-Dame", "Victor Hugo", "Novel", 1831, "A gothic novel about beauty, compassion, and injustice in medieval Paris.", "#8B4513");
        addBook("Dune", "Frank Herbert", "Science Fiction", 1965, "An epic science fiction novel about politics, ecology, and religious fervor on a desert planet.", "#8B7355");
        addBook("The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937, "A fantasy adventure about a small hobbit's unexpected journey to reclaim a dragon's treasure.", "#CD853F");
    }
    
    private void addBook(String title, String author, String genre, int year, String description, String color) throws Exception {
        Book book = new Book(title, author, genre, year, description);
        String filename = title.toLowerCase().replace(" ", "-") + ".svg";
        book.setCoverImageFilename(createPlaceholderImage(filename, color));
        bookRepository.save(book);
    }
    
    private String createPlaceholderImage(String filename, String color) throws Exception {
        String svgContent = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<svg width=\"200\" height=\"280\" xmlns=\"http://www.w3.org/2000/svg\">\n" +
            "  <defs>\n" +
            "    <linearGradient id=\"grad\" x1=\"0%\" y1=\"0%\" x2=\"100%\" y2=\"100%\">\n" +
            "      <stop offset=\"0%\" style=\"stop-color:" + color + ";stop-opacity:1\" />\n" +
            "      <stop offset=\"100%\" style=\"stop-color:" + darkenColor(color) + ";stop-opacity:1\" />\n" +
            "    </linearGradient>\n" +
            "  </defs>\n" +
            "  <rect width=\"200\" height=\"280\" fill=\"url(#grad)\"/>\n" +
            "  <rect x=\"10\" y=\"10\" width=\"180\" height=\"260\" fill=\"none\" stroke=\"white\" stroke-width=\"2\" opacity=\"0.5\"/>\n" +
            "  <text x=\"100\" y=\"130\" font-size=\"50\" fill=\"white\" text-anchor=\"middle\" font-family=\"Arial\" font-weight=\"bold\">📖</text>\n" +
            "</svg>";
        
        String uploadDir = System.getProperty("user.dir") + "/uploads";
        Files.createDirectories(Paths.get(uploadDir));
        Files.write(Paths.get(uploadDir, filename), svgContent.getBytes(StandardCharsets.UTF_8));
        
        return filename;
    }
    
    private String darkenColor(String color) {
        // Простое затемнение цвета
        if (color.startsWith("#")) {
            String hex = color.substring(1);
            int rgb = Integer.parseInt(hex, 16);
            int r = Math.max(0, (rgb >> 16 & 0xff) - 50);
            int g = Math.max(0, (rgb >> 8 & 0xff) - 50);
            int b = Math.max(0, (rgb & 0xff) - 50);
            return String.format("#%02x%02x%02x", r, g, b);
        }
        return "#000000";
    }
}

