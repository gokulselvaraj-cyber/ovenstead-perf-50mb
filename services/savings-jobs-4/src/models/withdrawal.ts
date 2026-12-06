export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Withdrawal {
  id: string;
  score: number;
  updatedAt: string;
  effectiveDate?: string;
  riskBand: string;
  currency: string;
  branchCode?: string;
  reasonCode: string;
  createdAt: string;
  amount?: number;
  term: number;
  ratePercent: number;
  limitAmount?: number;
  approvedBy: string;
  dueDate: string;
  feeAmount?: number;
  channel: string;
  expiryDate: string;
  attempts?: number;
  customerId: string;
  externalId: string;
  reference?: string;
  productCode: string;
  accountId: string;
  priority?: number;
  status: string;
  region: string;
  active?: boolean;
  note: string;
}
