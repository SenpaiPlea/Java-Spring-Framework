package movieCheckout.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmovie")
    private int idmovie;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "copies")
    private int copies;

    @JsonIgnore
    @OneToMany(mappedBy = "movie")
    private List<Checkout> movieCheckoutHistory;

    
    public int getIdmovie() {
		return idmovie;
	}

	public void setIdmovie(int idmovie) {
		this.idmovie = idmovie;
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

    public Movie(String title, String description, int copies) {
        this.title = title;
        this.description = description;
        this.copies = copies;
    }
    // getters and setters
}