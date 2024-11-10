module plant_tracker.persistence {
  requires com.fasterxml.jackson.core;
  requires com.fasterxml.jackson.annotation;
  requires com.fasterxml.jackson.databind;
  requires plant_tracker.core;
  requires spring.web;
requires org.mockito;
requires org.junit.jupiter.api;
  
  exports json;
}
