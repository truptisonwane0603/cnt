from scapy.all import rdpcap, Ether

def analyze_ethernet(file_path):
    packets = rdpcap(file_path)
    print(f"Total packets: {len(packets)}")
    
    for i, pkt in enumerate(packets[:5]):  # Show first 5 packets
        if Ether in pkt:
            eth = pkt[Ether]
            print(f"\nPacket {i+1}:")
            print(f"Source MAC: {eth.src}")
            print(f"Destination MAC: {eth.dst}")
            print(f"EtherType: {eth.type}")

if __name__ == "__main__":
    analyze_ethernet("../captures/sample_capture.pcap")
