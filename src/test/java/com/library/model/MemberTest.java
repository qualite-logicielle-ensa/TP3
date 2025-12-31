package com.library.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MemberTest {

    @Test
    void testDefaultConstructor() {
        Member member = new Member();
        assertNotNull(member);
        assertNull(member.getId());
        assertNull(member.getName());
        assertNull(member.getAddress());
        assertNull(member.getPhoneNumber());
    }

    @Test
    void testParameterizedConstructor() {
        Member member = new Member("John Doe", "123 Main St", "555-1234");

        assertNotNull(member);
        assertNull(member.getId()); // ID is null before persistence
        assertEquals("John Doe", member.getName());
        assertEquals("123 Main St", member.getAddress());
        assertEquals("555-1234", member.getPhoneNumber());
    }

    @Test
    void testSettersAndGetters() {
        Member member = new Member();

        member.setId(1L);
        member.setName("Jane Smith");
        member.setAddress("456 Oak Ave");
        member.setPhoneNumber("555-5678");

        assertEquals(1L, member.getId());
        assertEquals("Jane Smith", member.getName());
        assertEquals("456 Oak Ave", member.getAddress());
        assertEquals("555-5678", member.getPhoneNumber());
    }

    @Test
    void testNameSetter() {
        Member member = new Member();
        member.setName("Alice Johnson");
        assertEquals("Alice Johnson", member.getName());
    }

    @Test
    void testAddressSetter() {
        Member member = new Member();
        member.setAddress("789 Pine Rd");
        assertEquals("789 Pine Rd", member.getAddress());
    }

    @Test
    void testPhoneNumberSetter() {
        Member member = new Member();
        member.setPhoneNumber("555-9999");
        assertEquals("555-9999", member.getPhoneNumber());
    }

    @Test
    void testIdSetter() {
        Member member = new Member();
        member.setId(42L);
        assertEquals(42L, member.getId());
    }

    @Test
    void testToString() {
        Member member = new Member("Bob Wilson", "321 Elm St", "555-4321");
        member.setId(1L);

        String expectedString = "Member{id=1, name='Bob Wilson', address='321 Elm St', phoneNumber='555-4321'}";
        assertEquals(expectedString, member.toString());
    }

    @Test
    void testToStringWithNullId() {
        Member member = new Member("Charlie Brown", "555 Peanut Ln", "555-0000");

        String result = member.toString();
        assertTrue(result.contains("Charlie Brown"));
        assertTrue(result.contains("555 Peanut Ln"));
        assertTrue(result.contains("555-0000"));
    }

    @Test
    void testToStringWithNullOptionalFields() {
        Member member = new Member("David Lee", null, null);
        member.setId(2L);

        String expectedString = "Member{id=2, name='David Lee', address='null', phoneNumber='null'}";
        assertEquals(expectedString, member.toString());
    }

    @Test
    void testMemberWithOnlyRequiredFields() {
        Member member = new Member("Emma Watson", null, null);

        assertEquals("Emma Watson", member.getName());
        assertNull(member.getAddress());
        assertNull(member.getPhoneNumber());
    }
}
