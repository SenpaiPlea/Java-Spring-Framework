package movieCheckout.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name="movie")
public class Movie {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="idmovie")
	private int movie;
	
	@Column(name="title")
	private String title;
	
	@Column(name="description")
	private String description;
	
	@Column(name="copies")
	private int copies;
	
	@OneToMany(mappedBy = "movie")
	List<Checkout> movieCheckoutHistory;

	public int getMovie() {
		return movie;
	}

	public void setMovie(int movie) {
		this.movie = movie;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getCopies() {
		return copies;
	}

	public void setCopies(int copies) {
		this.copies = copies;
	}

	public List<Checkout> getMovieCheckoutHistory() {
		return movieCheckoutHistory;
	}

	public void setMovieCheckoutHistory(List<Checkout> movieCheckoutHistory) {
		this.movieCheckoutHistory = movieCheckoutHistory;
	}
	
	public Movie() {
		
	}

	public Movie(int movie, String title, String description, int copies) {
		super();
		this.movie = movie;
		this.title = title;
		this.description = description;
		this.copies = copies;
	}
	
	
	
	
	
	
	
	
}
