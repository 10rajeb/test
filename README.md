# Inventory Management App
![Logo](https://github.com/3310N/10_Rajeb_inventoryApp_finalV/raw/master/logo.jpg)

This is an Android application for managing inventory by scanning barcodes. The app allows users to scan barcodes, input the quantity, and specify the zone where the items are stored. The collected data can be exported to an Excel file and saved in the device's Downloads folder.

## Features

- Scan barcodes using DataWedge
- Manual entry of barcode, quantity, and zone
- Export scanned data to an Excel file
- Save the Excel file in the Downloads folder

## Table of Contents

- [Installation](#installation)
- [Usage](#usage)
- [Permissions](#permissions)
- [Contributing](#contributing)
- [License](#license)

## Installation

1. Clone the repository:
    ```sh
    git clone https://github.com/3310N/10_Rajeb_inventoryApp.git
    ```
2. Open the project in Android Studio.
3. Build and run the project on a Zebra device with DataWedge installed.

## Usage

1. Launch the app.
2. The splash screen will create and configure the DataWedge profile.
3. Enter the zone, barcode, and quantity manually.
4. Click "OK" to add the scanned data to the repository.
5. Click "Quit" to export the data to an Excel file and save it in the Downloads folder.

## Permissions

The app requires the following permissions:

- `WRITE_EXTERNAL_STORAGE`: To save the exported Excel file in the Downloads folder.

The app will request this permission upon installation. Make sure to grant permission to enable the export functionality.

## Contributing

Contributions are welcome! If you would like to contribute to this project, please follow these steps:

1. Fork the repository.
2. Create a new branch for your feature or bug fix:
    ```sh
    git checkout -b feature-name
    ```
3. Make your changes and commit them:
    ```sh
    git commit -m "Description of your changes"
    ```
4. Push your changes to your forked repository:
    ```sh
    git push origin feature-name
    ```
5. Open a pull request with a description of your changes.

## License

This project is licensed under the **10Rajeb Internal Use License**.

**Terms and Conditions:**

1. **Usage**: This software is provided solely for the internal use of 10Rajeb employees. It may not be used for any commercial purposes outside of 10Rajeb, nor may it be redistributed or sold.

2. **Restrictions**:
    - You may not sell, sublicense, or distribute this software to any third party.
    - Unauthorized use, duplication, or distribution of this software may result in legal action.

3. **Legal Action**:
    - If this software is used, sold, or otherwise distributed outside of its intended scope, legal action will be pursued to the fullest extent permitted by law.

4. **Support**:
    - Support is only provided to 10Rajeb employees. For support or inquiries, please contact [mehdimasbah@gmail.com](mailto:mehdimasbah@gmail.com).

**By using this software, you agree to comply with these terms.**

For more details, please contact [mehdimasbah@gmail.com](mailto:mehdimasbah@gmail.com).

