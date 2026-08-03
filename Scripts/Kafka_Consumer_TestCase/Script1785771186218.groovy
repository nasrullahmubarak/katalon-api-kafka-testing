import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.consumer.ConsumerRecords
import java.util.Properties

Properties props = new Properties()
props.put("bootstrap.servers", "localhost:9092")
props.put("group.id", "test-group")
props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")

KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)
consumer.subscribe(Arrays.asList("test-topic"))

ConsumerRecords<String, String> records = consumer.poll(1000)
for (record in records) {
    println("Received message: ${record.value()}")
}
consumer.close()
