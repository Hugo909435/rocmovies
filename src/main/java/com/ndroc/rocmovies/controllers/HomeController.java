package com.ndroc.rocmovies.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.entity.Style;
import com.ndroc.rocmovies.repository.StyleRepository;
import com.ndroc.rocmovies.repository.ProductorRepository;
import com.ndroc.rocmovies.repository.MovieRepository;
import com.ndroc.rocmovies.service.IMovieService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;

@Controller
public class HomeController {

    private final IMovieService movieService;
    private final StyleRepository styleRepository;
    private final ProductorRepository productorRepository;
    private final MovieRepository movieRepository;

    @Autowired
    public HomeController(@Qualifier("movieService1") IMovieService movieService,
                          StyleRepository styleRepository,
                          ProductorRepository productorRepository,
                          MovieRepository movieRepository) {
        this.movieService = movieService;
        this.styleRepository = styleRepository;
        this.productorRepository = productorRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String style,
            Model model) {

        List<Movie> movies = movieService.getListMovies();

        if (style != null && !style.isEmpty()) {
            movies = movies.stream()
                .filter(m -> m.getStyle() != null &&
                        m.getStyle().getStyleName().equalsIgnoreCase(style))
                .collect(Collectors.toList());
        }

        model.addAttribute("movies", movies);
        model.addAttribute("styles", styleRepository.findAll());
        model.addAttribute("selectedStyle", style);

        return "home";
    }

    @GetMapping("/film/{id}")
    public String movieDetail(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        System.out.println("Recherche du film avec ID: " + id);
        System.out.println("Films disponibles: " + movieService.getListMovies().size());
        movieService.getListMovies().forEach(m -> System.out.println("Film ID: " + m.getIdMovie() + " - " + m.getTitle()));

        return movieService.getMovieById(id)
            .map(movie -> {
                System.out.println("Film trouvé: " + movie.getTitle());
                model.addAttribute("movie", movie);
                return "movie-detail";
            })
            .orElseGet(() -> {
                System.out.println("Film non trouvé avec ID: " + id);
                redirectAttributes.addFlashAttribute("error", "Le film n°" + id + " n'existe pas");
                return "redirect:/";
            });
    }

    @GetMapping("/film/add")
    public String showAddMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        model.addAttribute("styles", styleRepository.findAll());
        model.addAttribute("productors", productorRepository.findAll());
        return "add-movie";
    }

    @PostMapping("/film/add")
    public String addMovie(@Valid @org.springframework.web.bind.annotation.ModelAttribute("movie") Movie movie,
                          BindingResult bindingResult,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("styles", styleRepository.findAll());
            model.addAttribute("productors", productorRepository.findAll());
            return "add-movie";
        }

        try {
            movieService.addMovie(movie);
            redirectAttributes.addFlashAttribute("success", "Le film '" + movie.getTitle() + "' a été ajouté avec succès !");
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de l'ajout du film : " + e.getMessage());
            model.addAttribute("styles", styleRepository.findAll());
            model.addAttribute("productors", productorRepository.findAll());
            return "add-movie";
        }
    }

    @PostMapping("/film/delete/{id}")
    public String deleteMovie(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            movieRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Le film a été supprimé avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression du film : " + e.getMessage());
        }
        return "redirect:/";
    }
}
