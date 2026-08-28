package com.aqichw.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for IssueValidator spam detection.
 */
class IssueValidatorTest {
    
    @Test
    void testValidIssue_NoSpam() {
        String title = "Fix NullPointerException in UserService";
        String body = "When calling getUserById with null parameter, " +
                     "a NullPointerException is thrown instead of returning Optional.empty()";
        assertTrue(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testSpamIssue_ExcessivePhoneNumbers() {
        String title = "Emergency Service";
        String body = "Call us at 400-808-2010 or 13800138000 for immediate assistance. " +
                     "Also reachable at 400-123-4567 and 13912345678";
        assertFalse(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testSpamIssue_ExcessiveKeywords() {
        String title = "道路救援服务";
        String body = "提供全天候道路救援、拖车服务、补胎换胎、汽车救援等全方位服务";
        assertFalse(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testSpamIssue_CombinedPattern() {
        String title = "坊子高速道路救援24小时";
        String body = "坊子汽车拖车服务汽车补胎换胎-坊子汽车救援-[2026悟空救援] " +
                     "热线【400-808-2010】全天候24小时服务";
        assertFalse(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testValidIssue_SinglePhoneNumber() {
        String title = "Contact Support";
        String body = "For technical issues, please call 400-123-4567";
        assertTrue(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testValidIssue_FewKeywords() {
        String title = "关于道路救援的讨论";
        String body = "讨论一下道路救援服务的改进方案";
        assertTrue(IssueValidator.isValidIssue(title, body));
    }
    
    @Test
    void testNullInputs() {
        assertFalse(IssueValidator.isValidIssue(null, "body"));
        assertFalse(IssueValidator.isValidIssue("title", null));
        assertFalse(IssueValidator.isValidIssue(null, null));
    }
    
    @Test
    void testEmptyStrings() {
        assertTrue(IssueValidator.isValidIssue("", ""));
        assertTrue(IssueValidator.isValidIssue("test", ""));
        assertTrue(IssueValidator.isValidIssue("", "test"));
    }
    
    @Test
    void testBoundary_ExactlyMaxPhoneNumbers() {
        String body = "Contact: 400-808-2010 and 13800138000";
        assertTrue(IssueValidator.isValidIssue("test", body));
