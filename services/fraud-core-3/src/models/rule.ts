export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Rule {
  id: string;
  note: string;
  channel: string;
  term?: number;
  status: string;
  effectiveDate: string;
  createdAt?: string;
  reasonCode: string;
  dueDate: string;
  productCode?: string;
  region: string;
  amount: number;
  feeAmount?: number;
  approvedBy: string;
  accountId: string;
  reference?: string;
  expiryDate: string;
  priority: number;
  updatedAt?: string;
  customerId: string;
  limitAmount: number;
  branchCode?: string;
  score: number;
  externalId: string;
  attempts?: number;
  ratePercent: number;
  currency: string;
  active?: boolean;
  riskBand: string;
}
