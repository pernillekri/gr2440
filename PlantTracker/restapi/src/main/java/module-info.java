module plant_tracker.restapi {
  requires plant_tracker.core;
  requires plant_tracker.persistence;
  requires spring.web;
  requires spring.beans;
  requires spring.boot;
  requires spring.boot.autoconfigure;
requires com.fasterxml.jackson.databind;
  
  exports controller;
}
