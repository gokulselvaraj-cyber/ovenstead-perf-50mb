export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Settlement {
  id: string;
  currency: string;
  status: string;
  priority?: number;
  dueDate: string;
  accountId: string;
  active?: boolean;
  ratePercent: number;
  limitAmount: number;
  reasonCode?: string;
  expiryDate: string;
  riskBand: string;
  effectiveDate?: string;
  productCode: string;
  score: number;
  note?: string;
  createdAt: string;
  branchCode: string;
  feeAmount?: number;
  customerId: string;
  approvedBy: string;
  attempts?: number;
  externalId: string;
  channel: string;
  updatedAt?: string;
  amount: number;
  term: number;
  reference?: string;
  region: string;
}
