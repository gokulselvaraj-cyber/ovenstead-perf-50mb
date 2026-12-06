export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface LoanApplication {
  id: string;
  accountId: string;
  dueDate: string;
  score?: number;
  attempts: number;
  externalId: string;
  expiryDate?: string;
  currency: string;
  channel: string;
  ratePercent?: number;
  productCode: string;
  customerId: string;
  effectiveDate?: string;
  region: string;
  branchCode: string;
  note?: string;
  approvedBy: string;
  feeAmount: number;
  riskBand?: string;
  amount: number;
  limitAmount: number;
  active?: boolean;
  reasonCode: string;
  reference: string;
  createdAt?: string;
  updatedAt: string;
  status: string;
  term?: number;
  priority: number;
}
