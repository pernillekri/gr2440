module plant_tracker.persistence {
  requires plant_tracker.core;
  requires com.fasterxml.jackson.core;
  requires com.fasterxml.jackson.annotation;
  requires com.fasterxml.jackson.databind;
  requires spring.web;
  
  exports json;
}
