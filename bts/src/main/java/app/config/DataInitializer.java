package app.config;

import app.model.*;
import app.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private SongService songService;
    
    @Autowired
    private VideoService videoService;
    
    @Autowired
    private ConcertService concertService;
    
    @Autowired
    private ImageService imageService;
    
    @Autowired
    private HistoryService historyService;
    
    @Autowired
    private NewsService newsService;
    
    @Autowired
    private AwardService awardService;
    
    @Autowired
    private Environment environment;

    @Override
    public void run(String... args) throws Exception {
        try {
            // Skip initialization in test profile
            String[] activeProfiles = environment.getActiveProfiles();
            for (String profile : activeProfiles) {
                if ("test".equals(profile)) {
                    System.out.println("Skipping data initialization in test profile");
                    return;
                }
            }
            
            // Check if data already exists
            if (songService.getAllSongs().isEmpty()) {
                System.out.println("Initializing sample BTS data...");
                initializeSongs();
                initializeVideos();
                initializeConcerts();
                initializeImages();
                initializeHistory();
                initializeNews();
                initializeAwards();
                System.out.println("Sample data initialization completed!");
            } else {
                System.out.println("Data already exists. Skipping initialization.");
            }
        } catch (Exception e) {
            System.err.println("Error initializing data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void initializeSongs() {
        Song song1 = new Song();
        song1.setTitle("Dynamite");
        song1.setArtist("BTS");
        song1.setAlbum("Map of the Soul: 7 ~ The Journey ~");
        song1.setReleaseYear("2020");
        song1.setDuration("3:43");
        song1.setGenre("Pop, Hip Hop");
        song1.setDescription("A disco-pop song that brings positive energy and good vibes. The song was produced by Max Martin, Shellback, and StarGate.");
        song1.setYoutubeUrl("https://www.youtube.com/watch?v=gdZLi9oWNZg");
        song1.setSpotifyUrl("https://open.spotify.com/track/5QgAEcEwtFYXBB34N7VB7O");
        song1.setImageUrl("https://dbkpop.com/wp-content/uploads/2021/10/bts_permission_to_dance_on_stage_teaser_1_all-2000x1413.jpg?w=500&h=400");
        songService.saveSong(song1);

        Song song2 = new Song();
        song2.setTitle("Butter");
        song2.setArtist("BTS");
        song2.setAlbum("Butter");
        song2.setReleaseYear("2021");
        song2.setDuration("2:44");
        song2.setGenre("Pop, Hip Hop");
        song2.setDescription("A smooth, sizzling summer song that is soft in the ears, warm in the heart and melts into your body.");
        song2.setYoutubeUrl("https://www.youtube.com/watch?v=bxdlW7V2bnY");
        song2.setSpotifyUrl("https://open.spotify.com/track/5oOZyqB3lKZN4UHDiWlhZ6");
        song2.setImageUrl("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=500&h=400");
        songService.saveSong(song2);

        Song song3 = new Song();
        song3.setTitle("Jungkook - Standing Next to You");
        song3.setArtist("Jungkook");
        song3.setAlbum("Golden");
        song3.setReleaseYear("2023");
        song3.setDuration("3:27");
        song3.setGenre("Pop");
        song3.setDescription("A captivating solo track from BTS member Jungkook's solo album Golden.");
        song3.setYoutubeUrl("https://www.youtube.com/watch?v=DhHt2NKiIJE");
        song3.setSpotifyUrl("https://open.spotify.com/track/0cqAMPjKvYYX7HCT9ycLPG");
        song3.setImageUrl("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&h=400");
        songService.saveSong(song3);
    }

    private void initializeVideos() {
        Video video1 = new Video();
        video1.setTitle("Dynamite Official Music Video");
        video1.setCategory("Music Video");
        video1.setReleaseDate("2020-08-21");
        video1.setDescription("Official music video for 'Dynamite' by BTS. Uploaded on the official HYBE Labels YouTube channel.");
        video1.setYoutubeUrl("https://www.youtube.com/watch?v=gdZLi9oWNZg");
        video1.setThumbnailUrl("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=320&h=180");
        video1.setDuration("3:43");
        video1.setViews(800000000L);
        videoService.saveVideo(video1);

        Video video2 = new Video();
        video2.setTitle("Butter Official Music Video");
        video2.setCategory("Music Video");
        video2.setReleaseDate("2021-05-21");
        video2.setDescription("Official music video for 'Butter' by BTS from their single album.");
        video2.setYoutubeUrl("https://www.youtube.com/watch?v=bxdlW7V2bnY");
        video2.setThumbnailUrl("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=320&h=180");
        video2.setDuration("2:44");
        video2.setViews(750000000L);
        videoService.saveVideo(video2);

        Video video3 = new Video();
        video3.setTitle("BTS Permission to Dance Documentary");
        video3.setCategory("Documentary");
        video3.setReleaseDate("2021-07-15");
        video3.setDescription("A behind the scenes documentary of the making of Permission to Dance music video.");
        video3.setYoutubeUrl("https://www.youtube.com/watch?v=vTjYrI8I0_w");
        video3.setThumbnailUrl("https://tse1.mm.bing.net/th/id/OIP.nFvzwtbX66Ev7vj8KHZmwQHaEK?r=0&rs=1&pid=ImgDetMain&o=7&rm=3");
        video3.setViews(100000000L);
        videoService.saveVideo(video3);
        
    }

    private void initializeConcerts() {
        Concert concert1 = new Concert();
        concert1.setName("BTS World Tour: LOVE YOURSELF");
        concert1.setDate("2024-06-15");
        concert1.setLocation("The Grand Arena");
        concert1.setCity("Seoul");
        concert1.setCountry("South Korea");
        concert1.setDescription("A spectacular world tour bringing the energy and passion of BTS to fans worldwide. Features performances of hit songs and special stage effects.");
        concert1.setTicketUrl("https://www.ticketmaster.com");
        concert1.setImageUrl("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&h=400");
        concert1.setVenue("The Grand Arena");
        concertService.saveConcert(concert1);

        Concert concert2 = new Concert();
        concert2.setName("BTS Permission to Dance Concert");
        concert2.setDate("2024-07-20");
        concert2.setLocation("Madison Square Garden");
        concert2.setCity("New York");
        concert2.setCountry("United States");
        concert2.setDescription("Permission to Dance on Stage - a groundbreaking concert experience with innovative stage design and choreography.");
        concert2.setTicketUrl("https://www.ticketmaster.com");
        concert2.setImageUrl("https://images.unsplash.com/photo-1487215078519-e21cc028cb29?w=500&h=400");
        concert2.setVenue("Madison Square Garden");
        concertService.saveConcert(concert2);
    }

    private void initializeImages() {
        Image image1 = new Image();
        image1.setTitle("BTS on Stage Performance");
        image1.setCategory("Concert");
        image1.setImageUrl("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&h=400");
        image1.setDateAdded("2024-01-15");
        image1.setDescription("The seven members performing in perfect synchronization on stage.");
        image1.setPhotographer("Official BTS Photography");
        imageService.saveImage(image1);

        Image image2 = new Image();
        image2.setTitle("BTS Photoshoot");
        image2.setCategory("Photoshoot");
        image2.setImageUrl("https://dbkpop.com/wp-content/uploads/2021/10/bts_permission_to_dance_on_stage_teaser_1_all-2000x1413.jpg?w=500&h=400");
        image2.setDateAdded("2024-01-20");
        image2.setDescription("Official photoshoot for magazine feature.");
        image2.setPhotographer("Official BTS Photography");
        imageService.saveImage(image2);

        Image image3 = new Image();
        image3.setTitle("BTS Album Cover - Map of the Soul");
        image3.setCategory("Album");
        image3.setImageUrl("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&h=400");
        image3.setDateAdded("2024-02-01");
        image3.setDescription("Official album cover art for Map of the Soul: 7");
        image3.setPhotographer("HYBE Design Team");
        imageService.saveImage(image3);
    }

    private void initializeHistory() {
        History history1 = new History();
        history1.setYear("2013");
        history1.setTitle("BTS Debut");
        history1.setDescription("BTS, also known as the Bangtan Boys, officially debuted on June 13, 2013, under Big Hit Entertainment with their first mini album '2 Cool 4 Skool'.");
        history1.setImageUrl("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=500&h=400");
        history1.setEventDate("2013-06-13");
        historyService.saveHistory(history1);

        History history2 = new History();
        history2.setYear("2016");
        history2.setTitle("Wings Album Release");
        history2.setDescription("BTS released their third studio album 'Wings', which marked a significant shift in their musical style and started their global expansion.");
        history2.setImageUrl("https://images.unsplash.com/photo-1487215078519-e21cc028cb29?w=500&h=400");
        history2.setEventDate("2016-10-10");
        historyService.saveHistory(history2);

        History history3 = new History();
        history3.setYear("2020");
        history3.setTitle("Dynamite Release");
        history3.setDescription("BTS released 'Dynamite', their first all-English single, which became a global phenomenon and topped the Billboard Hot 100.");
        history3.setImageUrl("https://dbkpop.com/wp-content/uploads/2021/10/bts_permission_to_dance_on_stage_teaser_1_all-2000x1413.jpg?w=500&h=400");
        history3.setEventDate("2020-08-21");
        historyService.saveHistory(history3);
    }

    private void initializeNews() {
        News news1 = new News();
        news1.setTitle("BTS Announces New Album");
        news1.setDate("2024-05-15");
        news1.setContent("BTS has announced the release of their highly anticipated new album. The group shared the exciting news with fans during a live stream event. The album will feature a fresh sound combining their signature style with new musical elements.");
        news1.setSummary("BTS announces the release of their new album with fresh musical direction.");
        news1.setImageUrl("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&h=400");
        news1.setSource("BTS Official");
        newsService.saveNews(news1);

        News news2 = new News();
        news2.setTitle("BTS Wins Grammy Award");
        news2.setDate("2024-02-04");
        news2.setContent("At the Grammy Awards 2024, BTS won the award for Best Pop Duo/Group Performance. This marks another significant achievement for the global music group. The members expressed their gratitude to ARMY (their fanbase) for their continuous support.");
        news2.setSummary("BTS wins Grammy Award for Best Pop Duo/Group Performance at 2024 Grammy Awards.");
        news2.setImageUrl("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&h=400");
        news2.setSource("Grammy Awards Official");
        newsService.saveNews(news2);

        News news3 = new News();
        news3.setTitle("BTS World Tour Announced");
        news3.setDate("2024-03-10");
        news3.setContent("BTS has officially announced their world tour 'Permission to Dance on Stage'. The tour will visit major cities across North America, Europe, Asia, and Latin America. Ticket sales begin on March 20, 2024.");
        news3.setSummary("BTS announces Permission to Dance on Stage world tour with multiple international dates.");
        news3.setImageUrl("https://images.unsplash.com/photo-1487215078519-e21cc028cb29?w=500&h=400");
        news3.setSource("BTS Official");
        newsService.saveNews(news3);
    }

    private void initializeAwards() {
        Award award1 = new Award();
        award1.setAwardName("Best Pop Duo/Group Performance");
        award1.setCategory("Music Performance");
        award1.setYear("2024");
        award1.setAwardingBody("Grammy Awards");
        award1.setDescription("BTS won this prestigious award for their song Dynamite at the 66th Grammy Awards ceremony.");
        award1.setImageUrl("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&h=400");
        awardService.saveAward(award1);

        Award award2 = new Award();
        award2.setAwardName("Top Duo/Group");
        award2.setCategory("Music Group");
        award2.setYear("2023");
        award2.setAwardingBody("Billboard Music Awards");
        award2.setDescription("BTS received this award recognizing their outstanding achievements and impact on the music industry.");
        award2.setImageUrl("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=500&h=400");
        awardService.saveAward(award2);

        Award award3 = new Award();
        award3.setAwardName("Album of the Year");
        award3.setCategory("Album");
        award3.setYear("2022");
        award3.setAwardingBody("MTV Video Music Awards");
        award3.setDescription("BTS' album 'Map of the Soul' was recognized as one of the best albums of the year.");
        award3.setImageUrl("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&h=400");
        awardService.saveAward(award3);
    }
}
