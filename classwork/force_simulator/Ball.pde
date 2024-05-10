class Ball {
  PVector location;
  PVector velocity;
  PVector acceleration;
  color c;
  float mass;
  
  Ball(float x, float y, float xVel, float yVel) {  
      location = new PVector(x, y); 
      velocity = new PVector(xVel, yVel);
      acceleration = new PVector(0, 0);
      c = color(random(255), random(255), random(255));
      mass = random(0.2, 2);
  }

 
  void move() {
    location.add(velocity);
    velocity.add(acceleration);
    // Every frame of animation should reset the previous accelartion.
    // Otherwise, acceleration will increase after each frame
    acceleration = new PVector(0, 0);
    velocity.limit(5);
  }

  void bounce() {
    float length = 50 * mass / 2;
    
    if (location.x < length || location.x > width - length) {
      velocity.x *= -1;
    }
    
    if (location.y < length || location.y > height - length) {
      velocity.y *= -1;
    }
  }
  
  void applyForce(PVector force) {
    // acceleration = force / mass
    acceleration = (acceleration.add(force)).div(mass);
    // Create a force vector
    // Update the acceleration vector applying the acceleraion formula
    // IMPORTANT: More than one force could be applied, so you need to add the forces
    // to have the net force
  }
  
  void display() {
    noStroke();
    fill(c);
    ellipse(location.x, location.y, 50 * mass, 50 * mass);
  }
}
