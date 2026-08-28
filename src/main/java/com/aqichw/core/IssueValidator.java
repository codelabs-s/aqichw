package com.aqichw.core;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Validates issue content for spam patterns and SEO manipulation.
 */
public class IssueValidator {
    
    private static final Pattern PHONE_NUMBER_PATTERN = 
        Pattern.compile("\\b1[3-9]\\d{9}\\b|\\b400-\\d{3,4}-\\d{3,4}\\b");
    
    private static final Pattern SPAM_KEYWORD_PATTERN = 
        Pattern.compile("(?i)(道路救援|拖车服务|补胎换胎|汽车救援|全天候|24小时)");
    
    private static final int MAX_PHONE_NUMBERS = 2;
    private static final int MAX_SPAM_KEYWORDS = 3;
    
    /**
     * Validates issue content and returns true if it appears to be legitimate.
     * Returns false if spam patterns are detected.
     */
    public static boolean isValidIssue(String title, String body) {
        if (title == null || body == null) {
            return false;
        }
        
        String combined = title + " " + body;
        
        // Check for excessive phone numbers
        Matcher phoneMatcher = PHONE_NUMBER_PATTERN.matcher(combined);
        int phoneCount = 0;
        while (phoneMatcher.find()) {
            phoneCount++;
        }
        if (phoneCount > MAX_PHONE_NUMBERS) {
            return false;
        }
        
        // Check for excessive spam keywords
        Matcher keywordMatcher = SPAM_KEYWORD_PATTERN.matcher(combined);
        int keywordCount = 0;
        while (keywordMatcher.find()) {
            keywordCount++;
        }
        return keywordCount <= MAX_SPAM_KEYWORDS;
    }
