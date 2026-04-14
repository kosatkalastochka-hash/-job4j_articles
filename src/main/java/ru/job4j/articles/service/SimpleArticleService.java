package ru.job4j.articles.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.job4j.articles.model.Article;
import ru.job4j.articles.model.Word;
import ru.job4j.articles.service.generator.ArticleGenerator;
import ru.job4j.articles.store.Store;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SimpleArticleService implements ArticleService {

    private static final Logger LOGGER = LoggerFactory.getLogger(SimpleArticleService.class.getSimpleName());

    private final ArticleGenerator articleGenerator;
    private final List<Word> words;

    public SimpleArticleService(ArticleGenerator articleGenerator, List<Word> words) {
        this.articleGenerator = articleGenerator;
        this.words = words;
    }

    @Override
    public void generate(int count, Store<Article> articleStore) {
        LOGGER.info("Генерация статей в количестве {}", count);
        IntStream.range(0, count)
                .peek(i -> LOGGER.info("Сгенерирована статья № {}", i))
                .mapToObj((x) -> articleGenerator.generate(words))
                        .forEach(articleStore::save);
    }
}
