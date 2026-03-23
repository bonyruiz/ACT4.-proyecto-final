int pot = A0;     
int led = 13;    

void setup() {
  pinMode(led, OUTPUT);
}

void loop() {
  int valor = analogRead(pot);

  if (valor > 500) {
    digitalWrite(led, HIGH);
  } else {
    digitalWrite(led, LOW);
  }
}