from scapy.all import rdpcap, TCP

def analyze_tcp(file_path):
    packets = rdpcap(file_path)
    
    for i, pkt in enumerate(packets[:5]):
        if TCP in pkt:
            tcp = pkt[TCP]
            print(f"\nPacket {i+1}:")
            print(f"Source Port: {tcp.sport}")
            print(f"Destination Port: {tcp.dport}")
            print(f"Sequence Number: {tcp.seq}")
            print(f"Ack Number: {tcp.ack}")
            print(f"Flags: {tcp.flags}")

if __name__ == "__main__":
    analyze_tcp("../captures/sample_capture.pcap")
