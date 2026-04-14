package ru.job4j.articles.service.generator;

import ru.job4j.articles.model.Article;
import ru.job4j.articles.model.Word;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RandomArticleGenerator implements ArticleGenerator {
    private final StringBuilder wordsBuilder = new StringBuilder(12000);
    private final List<Word>  wordsCopy;

    public RandomArticleGenerator(List<Word> words) {
        this.wordsCopy = new ArrayList<>(words);
    }

    @Override
    public Article generate(List<Word> words) {
        Collections.shuffle(wordsCopy);
        wordsBuilder.setLength(0);
        for (Word word : wordsCopy) {
            if (!wordsBuilder.isEmpty()) wordsBuilder.append(" ");
            wordsBuilder.append(word.getValue());
        }
        return new Article(wordsBuilder.toString());
    }
}
