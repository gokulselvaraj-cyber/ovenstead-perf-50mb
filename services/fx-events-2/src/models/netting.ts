export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Netting {
  id: string;
  effectiveDate: string;
  feeAmount: number;
  channel?: string;
  amount: number;
  ratePercent: number;
  priority?: number;
  reasonCode: string;
  riskBand: string;
  createdAt?: string;
  reference: string;
  dueDate: string;
  branchCode?: string;
  accountId: string;
  score: number;
  attempts?: number;
  status: string;
  limitAmount: number;
  note?: string;
  productCode: string;
  active: boolean;
  updatedAt?: string;
  customerId: string;
  approvedBy: string;
  term?: number;
  expiryDate: string;
  region: string;
  currency?: string;
  externalId: string;
}
