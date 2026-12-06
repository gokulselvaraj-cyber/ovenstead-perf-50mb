export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Token {
  id: string;
  externalId: string;
  dueDate: string;
  attempts?: number;
  priority: number;
  currency: string;
  expiryDate?: string;
  active: boolean;
  riskBand: string;
  note?: string;
  productCode: string;
  region: string;
  effectiveDate?: string;
  ratePercent: number;
  amount: number;
  status?: string;
  reasonCode: string;
  customerId: string;
  term?: number;
  accountId: string;
  approvedBy: string;
  createdAt?: string;
  limitAmount: number;
  score: number;
  reference?: string;
  channel: string;
  branchCode: string;
  updatedAt?: string;
  feeAmount: number;
}
