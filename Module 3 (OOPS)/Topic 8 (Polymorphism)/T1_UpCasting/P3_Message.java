package T1_UpCasting;

class Message {
void send() {
System.out.println("Message sent.");
}
}
class TextMessage extends Message {
void send() {
System.out.println("Text message sent.");
}
}
class VoiceMessage extends Message {
void send() {
System.out.println("Voice message sent.");
}
}
class VideoMessage extends Message {
void send() {
System.out.println("Video message sent.");
}
}

public class P3_Message {
	public static void main(String[] args) {
		Message Text = new TextMessage();
		Message Voice = new VideoMessage();
		Message Video = new VideoMessage();
		
		Text.send();
		Voice.send();
		Video.send();
	}
}
