package entity;

import jakarta.persistence.*;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Biography biography;

    public Long getId(){
        return this.id;
    }

    public void setName( String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setBiography(Biography biography){
        this.biography = biography;
    }

    public Biography getBiography(){
        return this.biography;
    }
}
